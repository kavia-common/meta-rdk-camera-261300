#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install plugins component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=64bddbc0a1bc6bc95e12a876435dd135"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/plugins/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=plugins \
           file://CMakeLists.txt \
          "
           
SRCREV_plugins = "${AUTOREV}"
SRCREV_FORMAT = "plugins"

DEPENDS = "rdk-logger"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DPLUGINS_PLATFORM_RPI"

INSANE_SKIP_${PN}-dev += "dev-elf"
