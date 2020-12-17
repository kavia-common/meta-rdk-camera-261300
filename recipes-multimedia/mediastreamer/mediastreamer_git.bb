#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install mediastreamer component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ac36d4e29a597ba2801ea166a234abdb"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/rdkc/mediastreamer/devices/rpi;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=mediastreamer \
          "

SRCREV_mediastreamer = "${AUTOREV}"
SRCREV_FORMAT = "mediastreamer"

DEPENDS = "mongoose gstreamer1.0 gstreamer1.0-plugins-base rdk-logger"
RDEPENDS_${PN} += "mongoose"

S = "${WORKDIR}/git"

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"
