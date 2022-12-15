SUMMARY = "This recipes is used to compile and install thumbnail component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"

SRC_URI = "${CMF_GIT_ROOT}/rdkc/components/opensource/thumbnail;protocol=${CMF_GIT_PROTOCOL};branch=${CMF_GIT_BRANCH};name=thumbnail \
           file://CMakeLists.txt \
           file://smart_thumbnail \
           file://smart_thumbnail_cvr_lite \
           file://src \
          "
DEPENDS = "configmgr httpclients-utility rdk-logger opencv rbus libsyswrapper plugins mongoose"
RDEPENDS_${PN} += "libsyswrapper"

SRCREV_thumbnail= "${AUTOREV}"
SRCREV_FORMAT = "thumbnail"

S = "${WORKDIR}/git"

TARGET_CFLAGS_append = "-fpermissive"

TARGET_CFLAGS_append_dunfell = " \
    -I${STAGING_INCDIR} \
    -I${STAGING_INCDIR}/opencv4 \
    -I${STAGING_INCDIR}/rtmessage \
"

do_configure_prepend() {

cp ${WORKDIR}/CMakeLists.txt ${S}
cp ${WORKDIR}/smart_thumbnail/CMakeLists.txt ${S}/smart_thumbnail/
cp ${WORKDIR}/smart_thumbnail_cvr_lite/CMakeLists.txt ${S}/smart_thumbnail_cvr_lite/
cp ${WORKDIR}/src/CMakeLists.txt ${S}/src/

}

inherit cmake coverity

INSANE_SKIP_${PN}-dev += "dev-elf"
INSANE_SKIP_${PN} += "build-deps"

FILES_${PN} += "/usr/*"

ALLOW_EMPTY_${PN} = "1"

TARGET_CFLAGS_append_rpi += "-DTHUMBNAIL_PLATFORM_RPI"
