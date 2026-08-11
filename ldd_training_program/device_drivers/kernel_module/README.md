# Kernel Module

## Example Makefile pattern

```make
obj-m += hello.o

all:
	make -C $(KDIR) M=$(PWD) ARCH=$(ARCH) CROSS_COMPILE=$(CROSS_COMPILE) modules

clean:
	make -C $(KDIR) M=$(PWD) clean
```

## Build

```bash
export ARCH=arm
export CROSS_COMPILE=arm-linux-gnueabihf-
export KDIR=/path/to/kernel

make
```

## Test on target

```bash
insmod hello.ko
dmesg | tail
lsmod
rmmod hello
dmesg | tail
```
