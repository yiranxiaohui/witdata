#!/bin/bash
cd bin || exit

bash build.sh

docker build -t web.yunnet.top:12500/witdata-docker .