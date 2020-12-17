
FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

SRC_URI_append_morty = " file://gstreamer1.0-plugins-bad_1.patch"
