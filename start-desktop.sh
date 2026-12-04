
#!/bin/bash

set -e

export DISPLAY=:0

echo "Starting virtual display..."

Xvfb :0 -screen 0 1280x800x24 &
sleep 2

echo "Starting desktop..."

openbox-session &
sleep 2

echo "Starting VNC server..."

x11vnc \
  -display :0 \
  -localhost \
  -forever \
  -shared \
  -nopw \
  -rfbport 5900 &

sleep 2

echo "Starting noVNC browser server..."

websockify \
  --web=/usr/share/novnc \
  6080 \
  localhost:5900
