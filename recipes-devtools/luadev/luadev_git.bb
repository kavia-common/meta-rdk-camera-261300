#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install lua-dev component"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://lua.h;md5=4d005694d896524f5b8e62d4480de5bb"

SRCREV = "297965244f074a93ceb23d6794439065d328a73e"

SRC_URI = "git://github.com/rdkcteam/lua-dev;protocol=https \
           file://CMakeLists.txt \
	   "

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

ALLOW_EMPTY_${PN} = "1"

