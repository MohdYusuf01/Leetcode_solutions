# Read from the file file.txt and print its transposed content to stdout.
#!/bin/bash
awk '
{
    for (i = 1; i <= NF; i++) {
        arr[i] = (NR == 1 ? $i : arr[i] " " $i)
    }
}
END {
    for (i = 1; i <= NF; i++) {
        print arr[i]
    }
}' file.txt
