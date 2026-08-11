DESTINATION = "libiec61850 Example"
LICENSE = "GPL-3"
LIC_FILES_CHKSUM = "file://COPYING;md5=d32239bcb673463ab874e80d47fae504"
SRC_URI = "https://github.com/mz-automation/libiec61850/archive/refs/tags/v1.6.1.tar.gz"
SRC_URI[sha256sum] = "64113483eea8aec4f18cef9f8bb3c872585b2c67566824c4373db257bcc7bf8e"

S="${WORKDIR}/libiec61850-1.6.1"
do_compile(){
    cd ${S}
    make
}
do_install(){
    make DESTDIR=${D} install
}
