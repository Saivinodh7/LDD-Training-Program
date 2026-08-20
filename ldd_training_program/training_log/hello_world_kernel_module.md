# Task 02 - Hello World Kernel Module

## Objective

Build a minimal out-of-tree kernel module for the target kernel.

## Example source

The module should have:

```c
static int __init hello_init(void)
{
    pr_info("Hello World: Driver loaded\n");
    return 0;
}

static void __exit hello_exit(void)
{
    pr_info("Hello World: Driver unloaded\n");
}
```

with:

```c
module_init(hello_init);
module_exit(hello_exit);
MODULE_LICENSE("GPL");
```

## Makefile pattern

```make
obj-m += hello_driver.o

all:
	make -C $(KDIR) M=$(PWD) ARCH=$(ARCH) \
		CROSS_COMPILE=$(CROSS_COMPILE) modules

clean:
	make -C $(KDIR) M=$(PWD) clean
```

## Build

```bash
export ARCH=arm
export CROSS_COMPILE=arm-linux-gnueabihf-
export KDIR=$HOME/linux-imx/linux-imx

make
```

## Target test

```bash
insmod hello_driver.ko
dmesg | tail -n 20
lsmod | grep hello
rmmod hello_driver
dmesg | tail -n 20
```

Expected messages:

```text
Hello World: Driver loaded
Hello World: Driver unloaded
```

## Important lesson

A kernel module must be built against the same kernel configuration/version
and architecture expected by the target. A module built for another kernel
can fail with an ELF error or vermagic mismatch.
