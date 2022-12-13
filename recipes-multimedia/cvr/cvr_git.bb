SUMMARY = "This recipes is used to compile and install cvr  component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=227fbf780b00d64b7b6c38c36b170b12"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/cvr;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=cvr \
           file://CMakeLists.txt \
           file://upload \
           file://polling \
           file://core \
           file://kvs \
          "
SRCREV_cvr = "${AUTOREV}"
SRCREV_FORMAT = "cvr"

DEPENDS = "plugins configmgr libsyswrapper httpclients-utility kvs rbus"
RDEPENDS_${PN} += "libsyswrapper"

S = "${WORKDIR}/git"

CFLAGS += "-I${STAGING_INCDIR}/rtmessage"
CXXFLAGS += "-I${STAGING_INCDIR}/rtmessage"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/upload/CMakeLists.txt ${S}/legacy/upload/
cp ${WORKDIR}/polling/CMakeLists.txt ${S}/polling/
cp ${WORKDIR}/core/CMakeLists.txt ${S}/legacy/core/
cp ${WORKDIR}/kvs/clipupload/CMakeLists.txt ${S}/kvs/clipupload
cp ${WORKDIR}/kvs/clipupload/upload/CMakeLists.txt ${S}/kvs/clipupload/upload/
cp ${WORKDIR}/kvs/clipupload/core/CMakeLists.txt ${S}/kvs/clipupload/core/
cp ${WORKDIR}/kvs/frameupload/CMakeLists.txt ${S}/kvs/frameupload/

}

inherit cmake coverity

TARGET_CFLAGS_append_rpi += "-DCVR_PLATFORM_RPI"

TARGET_CFLAGS += "-fpermissive"

INSANE_SKIP_${PN}-dev += "dev-elf"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

INSANE_SKIP_${PN} += "build-deps"
