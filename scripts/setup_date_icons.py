#!/usr/bin/env python3
"""Generate numbered launcher icons and configure Android date-icon aliases."""
import os
import struct
import zlib
import xml.etree.ElementTree as ET

ANDROID_URI = "http://schemas.android.com/apk/res/android"
ANDROID = "{" + ANDROID_URI + "}"
ET.register_namespace("android", ANDROID_URI)
RES = "android/app/src/main/res"
MANIFEST = "android/app/src/main/AndroidManifest.xml"

# Compact 5x7 bitmap font, scaled into a crisp calendar page.
FONT = {
 "0":["01110","10001","10011","10101","11001","10001","01110"],
 "1":["00100","01100","00100","00100","00100","00100","01110"],
 "2":["01110","10001","00001","00010","00100","01000","11111"],
 "3":["11110","00001","00001","01110","00001","00001","11110"],
 "4":["00010","00110","01010","10010","11111","00010","00010"],
 "5":["11111","10000","10000","11110","00001","00001","11110"],
 "6":["01110","10000","10000","11110","10001","10001","01110"],
 "7":["11111","00001","00010","00100","01000","01000","01000"],
 "8":["01110","10001","10001","01110","10001","10001","01110"],
 "9":["01110","10001","10001","01111","00001","00001","01110"],
}

def png(path, day):
    w = h = 192
    px = [[(23,23,23,255) for _ in range(w)] for _ in range(h)]
    def rect(x0,y0,x1,y1,c):
        for y in range(max(0,y0), min(h,y1)):
            for x in range(max(0,x0), min(w,x1)):
                px[y][x] = c
    # White calendar sheet with a red header and soft dark outline.
    rect(25,20,167,174,(8,8,8,255))
    rect(29,16,163,170,(250,248,244,255))
    rect(29,16,163,59,(190,55,63,255))
    rect(52,9,62,32,(250,248,244,255))
    rect(130,9,140,32,(250,248,244,255))
    # Small calendar grid marks.
    for y in (78,91,104):
        for x in (49,67,85,103,121,139):
            rect(x,y,x+5,y+5,(205,201,194,255))
    text = str(day)
    scale = 13 if len(text) == 1 else 10
    gap = 3
    width = len(text)*5*scale + (len(text)-1)*gap*scale
    start_x = (w-width)//2
    start_y = 116 if len(text) == 1 else 119
    for i,ch in enumerate(text):
        for gy,row in enumerate(FONT[ch]):
            for gx,on in enumerate(row):
                if on == "1":
                    x = start_x + i*(5*scale+gap*scale) + gx*scale
                    y = start_y + gy*scale
                    rect(x,y,x+scale,y+scale,(35,38,42,255))
    raw = b"".join(b"\x00" + bytes(sum((list(c) for c in row), [])) for row in px)
    def chunk(kind,data):
        return struct.pack(">I",len(data))+kind+data+struct.pack(">I",zlib.crc32(kind+data)&0xffffffff)
    data = b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR",struct.pack(">2I5B",w,h,8,6,0,0,0)) + chunk(b"IDAT",zlib.compress(raw,9)) + chunk(b"IEND",b"")
    with open(path,"wb") as f: f.write(data)

os.makedirs(os.path.join(RES,"drawable-nodpi"),exist_ok=True)
for day in range(1,32):
    png(os.path.join(RES,"drawable-nodpi",f"date_icon_{day:02d}.png"),day)

tree = ET.parse(MANIFEST)
root = tree.getroot()
app = root.find("application")
if app is None:
    raise SystemExit("AndroidManifest.xml has no application element")

main = None
for activity in app.findall("activity"):
    for filt in list(activity.findall("intent-filter")):
        actions = [x.get(ANDROID+"name") for x in filt.findall("action")]
        cats = [x.get(ANDROID+"name") for x in filt.findall("category")]
        if "android.intent.action.MAIN" in actions and "android.intent.category.LAUNCHER" in cats:
            main = activity
            activity.remove(filt)
            break
if main is None:
    raise SystemExit("Could not find the MainActivity launcher intent filter")

# Avoid duplicate aliases/receivers if the build step is rerun.
for child in list(app):
    name = child.get(ANDROID+"name","")
    if name.startswith(".DateIcon") or name == ".DateIconReceiver":
        app.remove(child)

for day in range(1,32):
    alias = ET.SubElement(app,"activity-alias")
    alias.set(ANDROID+"name",f".DateIcon{day:02d}")
    alias.set(ANDROID+"targetActivity",main.get(ANDROID+"name"))
    alias.set(ANDROID+"enabled","true" if day == 1 else "false")
    alias.set(ANDROID+"exported","true")
    alias.set(ANDROID+"icon",f"@drawable/date_icon_{day:02d}")
    alias.set(ANDROID+"label","Calender")
    filt = ET.SubElement(alias,"intent-filter")
    action = ET.SubElement(filt,"action"); action.set(ANDROID+"name","android.intent.action.MAIN")
    category = ET.SubElement(filt,"category"); category.set(ANDROID+"name","android.intent.category.LAUNCHER")

receiver = ET.SubElement(app,"receiver")
receiver.set(ANDROID+"name",".DateIconReceiver")
receiver.set(ANDROID+"enabled","true")
receiver.set(ANDROID+"exported","true")
filt = ET.SubElement(receiver,"intent-filter")
for action_name in ("android.intent.action.DATE_CHANGED","android.intent.action.TIME_SET",
                    "android.intent.action.TIMEZONE_CHANGED","android.intent.action.BOOT_COMPLETED",
                    "android.intent.action.MY_PACKAGE_REPLACED"):
    action = ET.SubElement(filt,"action"); action.set(ANDROID+"name",action_name)

ET.indent(tree, space="    ")
tree.write(MANIFEST, encoding="utf-8", xml_declaration=True)
print("Generated 31 date icons and launcher aliases.")
