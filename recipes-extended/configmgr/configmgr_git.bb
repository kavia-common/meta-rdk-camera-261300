#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install configmgr component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "git://${RDK_GIT}/rdk/components/generic/rdkc/configMgr/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};name=configmgr \
           file://CMakeLists.txt \
          "

DEPENDS = "httpclients-utility"

SRCREV_configmgr = "${AUTOREV}"
SRCREV_FORMAT = "configmgr"

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DCONFIGMGR_PLATFORM_RPI"
