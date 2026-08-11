DESCRIPTION = "libmodbus library"
LICENSE = "LGPL-2.1"
LIC_FILES_CHKSUM = "file://COPYING.LESSER;md5=4fbd65380cdd255951079008b364516c"
SRC_URI = "git://github.com/stephane/libmodbus.git;protocol=https"
DEPENDS = "autoconf-native automake-native libtool-native"
S = "${WORKDIR}/git"
SRCREV = "890e689b9e6a806e26d7072e142cf2b3bda62755"
do_configure() {
        ./autogen.sh
        ./configure --host=${HOST_SYS} --prefix=/usr
}

do_compile() {
    make
}

do_install() {
    make DESTDIR=${D} install
}
