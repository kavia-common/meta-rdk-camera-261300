#RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2016 RDK Management, LLC. All rights reserved.
# ============================================================================
#

SUMMARY = "This recipes is used to compile and install Tinyxml component"

LICENSE = "zlib"
LIC_FILES_CHKSUM = "file://README.md;md5=9d53471f67b11fd14c7846a8ce806f7f"

SRCREV = "e44849ee8106f4db09a1155b6ea8f54ed5ab468f"

SRC_URI = "git://github.com/rdkcteam/tinyxml;protocol=https \
	   file://CMakeLists.txt \
          "

S = "${WORKDIR}/git"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

ALLOW_EMPTY_${PN} = "1"
