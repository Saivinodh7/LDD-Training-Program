# Embedded Linux Architecture

```text
+------------------------------------------------+
|                 User Space                     |
| Applications / Shell / Libraries               |
+------------------------------------------------+
|                Root Filesystem                 |
+------------------------------------------------+
|                 Linux Kernel                   |
| Drivers / GPIO / I2C / UART / Filesystem      |
+------------------------------------------------+
|                 Device Tree                    |
| Hardware description / pin mux / resources     |
+------------------------------------------------+
|                    U-Boot                      |
| Board init / environment / kernel loading      |
+------------------------------------------------+
|                 Boot ROM                       |
+------------------------------------------------+
|                 i.MX6ULL                       |
+------------------------------------------------+
```

Yocto sits around the build process and generates the components needed for
the target image.
