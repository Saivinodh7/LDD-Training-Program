# Linux Device Drivers

## Kernel module lifecycle

```bash
insmod module.ko
lsmod
dmesg
rmmod module
```

## Module information

```bash
modinfo module.ko
```

## Driver development flow

```text
Device Tree / hardware
        |
        v
Kernel driver
        |
        v
Probe
        |
        v
Device registration
        |
        v
User-space interface
```
