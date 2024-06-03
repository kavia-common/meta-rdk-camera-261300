SUMMARY = "This recipes is used to compile and install camera-hal component"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7bf031bee558bf4e8f06f158534955ef"

SRC_URI = "${RDK_GENERIC_ROOT_GIT}/camera-hal/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git;name=camera-hal"
SRC_URI += "${RDK_GENERIC_ROOT_GIT}/streamerhal/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git/streamer;name=camera-halstreamer"
SRC_URI += "${RDK_GENERIC_ROOT_GIT}/sensorhal/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git/sensor;name=camera-halsensor"
SRC_URI += "${RDK_GENERIC_ROOT_GIT}/camera/ledmgr/generic;protocol=${RDK_GIT_PROTOCOL};branch=${RDK_GIT_BRANCH};destsuffix=git/led;name=camera-halled"

SRCREV_camera-hal = "${AUTOREV}"
SRCREV_camera-halstreamer = "${AUTOREV}"
SRCREV_camera-halstreamer-soc = "${AUTOREV}"
SRCREV_camera-halsensor = "${AUTOREV}"
SRCREV_camera-halsensor-soc = "${AUTOREV}"
SRCREV_camera-halled = "${AUTOREV}"
SRCREV_camera-halled-soc = "${AUTOREV}"
SRCREV_camera-halbattery = "${AUTOREV}"
SRCREV_camera-halbattery-soc = "${AUTOREV}"
SRCREV_FORMAT = "camera-hal_camera-halstreamer_camera-halstreamer-soc_camera-halsensor_camera-halsensor-soc_camera-halbattery_camera-halbattery-soc_camera-halled_camera-halled-soc"

S = "${WORKDIR}/git"
export RDK_PROJECT_ROOT_PATH="${S}"

CXXFLAGS  += " -fstack-protector -Wno-error -O3 -fPIC -Wno-error=int-to-pointer-cast -Wno-error=pointer-to-int-cast -fno-aggressive-loop-optimizations -fno-strict-aliasing "

CFLAGS  += " -fstack-protector -Wno-error -O3 -fPIC -Wno-error=int-to-pointer-cast -Wno-error=pointer-to-int-cast -fno-aggressive-loop-optimizations -fno-strict-aliasing "

do_install_append() {

    install -d ${D}${sysconfdir} ${D}${libdir} ${D}${prefix}/local/bin/ ${D}${bindir}/
    if [ -f "${S}/streamer/soc/img/xfinity_logo.bmp" ]; then
        cp -f ${S}/streamer/soc/img/xfinity_logo.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/xfinity_logo_1080p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/xfinity_logo_1080p.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/xfinity_logo_360p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/xfinity_logo_360p.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/cox.bmp" ]; then
        cp -f ${S}/streamer/soc/img/cox.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/helix_logo.bmp" ]; then
        cp -f ${S}/streamer/soc/img/helix_logo.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/helix_logo_1080p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/helix_logo_1080p.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/helix_logo_360p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/helix_logo_360p.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/rogers_logo.bmp" ]; then
        cp -f ${S}/streamer/soc/img/rogers_logo.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/rogers_logo_1080p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/rogers_logo_1080p.bmp ${D}${sysconfdir}
    fi

    if [ -f "${S}/streamer/soc/img/rogers_logo_360p.bmp" ]; then
        cp -f ${S}/streamer/soc/img/rogers_logo_360p.bmp ${D}${sysconfdir}
    fi

    # Remove existing ledhal copied from image_tools
    if [ -h ${D}${libdir}/libledhal.so ]; then
        unlink ${D}${libdir}/libledhal.so
    fi
    rm -rf ${D}${libdir}/libledhal.so.0.0
    # cp ${WORKDIR}/image/usr/lib/*.so ${D}${libdir}/

    install -d ${D}${includedir}/streamer/
    cp ${S}/streamer/xBroker/xStreamerAgent.h ${D}${includedir}/streamer/
    cp ${S}/streamer/stream_hal_api.h ${D}${includedir}/streamer/
    cp ${S}/streamer/xBroker/xProducer/include/xStreamerProducer.h ${D}${includedir}/streamer/
    cp ${S}/streamer/xBroker/xConsumer/xStreamerConsumer.h ${D}${includedir}/streamer/
    cp ${S}/streamer/xaudio/xaudioapi.h ${D}${includedir}/streamer/
    cp ${S}/sensor/image_process_hal_api.h ${D}${includedir}/streamer/
    cp ${S}/led/ledhal.h ${D}${includedir}/streamer/
    cp ${S}/led/soc/ledmgrlogger.h ${D}${includedir}/streamer/

    rm -rf ${D}/usr/bin/xstream_test
}

inherit cmake coverity

