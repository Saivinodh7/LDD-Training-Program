# libmodbus BitBake Recipe

The training included compiling libmodbus outside Yocto and then converting
the work into a BitBake recipe.

Recommended recipe workflow:

```text
Source
  |
  v
libmodbus recipe
  |
  +--> do_fetch
  +--> do_configure
  +--> do_compile
  +--> do_install
  |
  v
Package
  |
  v
Image / RootFS
```

Useful commands:

```bash
bitbake -e libmodbus
bitbake -c configure libmodbus
bitbake -c compile libmodbus
bitbake -c install libmodbus
bitbake libmodbus
```

Do not copy host `/usr/local/lib` binaries into the target rootfs. Build the
library for the target through the Yocto recipe.
