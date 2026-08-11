DESCRIPTION = "Hello World using CMake"
LICENSE = "CLOSED"

DEPENDS += "cmake-native"

SRC_URI = "file://hello.c \
           file://CMakeLists.txt"

S = "${WORKDIR}"
B = "${WORKDIR}/build"

do_configure() {
    mkdir -p ${B}

    cd ${B}

    cmake ..
}

do_compile() {
    make
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/hello ${D}${bindir}/hellocmake
}
