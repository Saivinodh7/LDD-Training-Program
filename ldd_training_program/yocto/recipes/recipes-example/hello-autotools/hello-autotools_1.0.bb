DESCRIPTION = "Hello World using Autotools"
LICENSE = "CLOSED"

DEPENDS = "autoconf-native automake-native"

SRC_URI = "file://hello.c \
           file://configure.ac \
           file://Makefile.am"

S = "${WORKDIR}"

do_configure() {
    autoreconf -fi

    ./configure \
        --host=${HOST_SYS} \
        --build=${BUILD_SYS} \
        --prefix=/usr
}

do_compile() {
    make
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello ${D}${bindir}/hello-autotools
}
