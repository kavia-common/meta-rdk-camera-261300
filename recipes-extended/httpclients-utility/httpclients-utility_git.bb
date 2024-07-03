SUMMARY = "This recipes is used to compile and install utility component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/httpClients;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=utility \
	   file://CMakeLists.txt \
	   file://sysUtils \
	   file://httpclient \
	   file://RFCConfig \
	   file://dynamicLogging \
	   file://misc \
	   file://xPKIUtils \
	  "

SRCREV_utility = "${AUTOREV}"
SRCREV_FORMAT = "utility"

DEPENDS = "curl rdk-logger rbus libsyswrapper"

S = "${WORKDIR}/git"

CFLAGS += "-I${STAGING_INCDIR}/rtmessage"
CXXFLAGS += "-I${STAGING_INCDIR}/rtmessage"
CXXFLAGS += "-I${STAGING_INCDIR}/"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/sysUtils/CMakeLists.txt ${S}/sysUtils/
cp ${WORKDIR}/httpclient/CMakeLists.txt ${S}/httpclient/
cp ${WORKDIR}/RFCConfig/CMakeLists.txt ${S}/RFCConfig/
cp ${WORKDIR}/dynamicLogging/CMakeLists.txt ${S}/dynamicLogging/
cp ${WORKDIR}/dynamicLogging/util/CMakeLists.txt ${S}/dynamicLogging/util/
cp ${WORKDIR}/misc/CMakeLists.txt ${S}/misc/
cp ${WORKDIR}/xPKIUtils/CMakeLists.txt ${S}/xPKIUtils/

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

