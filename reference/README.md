# Reference material

This directory is for metadata, notes and legally redistributable reference artifacts only. Keep original large archives outside the Git working tree where possible.

Suggested local layout:

```text
reference/
  firmware/
    android14-y200e/       # extracted, selectively chosen reference files only
  kernel/
    sm4450-source-notes/   # source provenance, version and DTS findings
  vivo-extraction-notes/   # inventories and non-sensitive analysis reports
```

Do not commit complete firmware archives, boot/vendor_boot images, proprietary APKs/JARs, raw partition dumps, userdata, keys, credentials or personal data. Store archives outside this repository and record their filename, source URL, hash, model/region and Android build in local notes.
