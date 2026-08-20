# Task 05 - Kernel Module Troubleshooting

## 1. `Exec format error` / ELF error

Example symptom:

```text
insmod: ERROR: could not insert module ...: Invalid module format
```

or an ELF/header-related error.

Check:

```bash
file hello_driver.ko
uname -a
modinfo hello_driver.ko
```

Rebuild with the correct:

```bash
ARCH=arm
CROSS_COMPILE=arm-linux-gnueabihf-
KDIR=<matching-kernel-tree>
```

## 2. Vermagic mismatch

Check:

```bash
modinfo hello_driver.ko | grep vermagic
uname -r
```

A module compiled against a different kernel tree/configuration can be rejected.

## 3. Kernel headers/generated files missing

Symptoms can include missing generated headers such as:

```text
include/generated/autoconf.h
```

Use a properly prepared/configured kernel tree and build the external module
through the kernel build system:

```bash
make -C $KDIR M=$PWD ARCH=arm \
    CROSS_COMPILE=arm-linux-gnueabihf- modules
```

## 4. Module loads but `probe()` is not called

Check:

```bash
dmesg | tail -n 100
ls /proc/device-tree/
```

Then verify:

- driver registration
- `compatible` string
- DT node status
- kernel configuration
- module loading
- correct DTB

## 5. `probe()` runs but GPIO fails

Check:

```bash
dmesg | grep -i gpio
gpioinfo
cat /sys/kernel/debug/gpio
```

Then verify pin mux and physical wiring.

## 6. Out-of-tree module taint

A message such as:

```text
loading out-of-tree module taints kernel
```

is a warning about the module being outside the in-tree kernel source. It is
not by itself proof that the driver failed.

## Debug rule

Always capture:

```bash
dmesg | tail -n 100
uname -a
modinfo <module>.ko
```

before changing the code.
