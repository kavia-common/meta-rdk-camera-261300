SUMMARY = "This recipes is used to compile and install utility component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/httpClients;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=utility \
	  "

SRCREV_utility = "${AUTOREV}"
SRCREV_FORMAT = "utility"

DEPENDS = "curl rdk-logger rbus libsyswrapper"

S = "${WORKDIR}/git"

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

