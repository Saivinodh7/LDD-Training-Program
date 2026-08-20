SUMMARY = "LDD training hello kernel module"
DESCRIPTION = "Example out-of-tree kernel module for the LDD training program"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://hello_driver.c;beginline=1;endline=1;md5=1b3fc5dd36f544445d38227ffb93c3e7"

inherit module

SRC_URI = "file://hello_driver.c \
           file://Makefile"

S = "${WORKDIR}"
