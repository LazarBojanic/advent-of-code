import os
import sys

JAVA_BASE_PATH = r"src/main/java/com/lazar/adventofcode"
RESOURCES_BASE_PATH = r"src/main/resources"
BASE_PACKAGE = "com.lazar.adventofcode"

DAYS = 12


JAVA_TEMPLATE = """package {package};

import com.lazar.adventofcode.core.App;

public class {class_name} implements App {{
\t@Override
\tpublic void run() throws Exception {{

\t}}
}}
"""


def create_file_if_missing(path, content=""):
    if not os.path.exists(path):
        with open(path, "w", encoding="utf-8") as f:
            f.write(content)


def parse_args():
    if len(sys.argv) < 3:
        print("Usage:")
        print("  python create_advent.py <code|resources|both> <year>")
        print("  python create_advent.py <code|resources|both> <startYear> <endYear>")
        sys.exit(1)

    mode = sys.argv[1].lower()
    if mode not in ("code", "resources", "both"):
        print("First argument must be one of: code, resources, both")
        sys.exit(1)

    if len(sys.argv) == 3:
        start = end = int(sys.argv[2])
    elif len(sys.argv) == 4:
        start = int(sys.argv[2])
        end = int(sys.argv[3])
    else:
        print("Invalid number of arguments")
        sys.exit(1)

    if start > end:
        start, end = end, start

    return mode, start, end


def create_code(year):
    year_java_dir = os.path.join(JAVA_BASE_PATH, f"adventofcode{year}")
    os.makedirs(year_java_dir, exist_ok=True)

    for day in range(1, DAYS + 1):
        day_str = f"day{day:02d}"
        day_java_dir = os.path.join(year_java_dir, day_str)
        os.makedirs(day_java_dir, exist_ok=True)

        package = f"{BASE_PACKAGE}.adventofcode{year}.{day_str}"

        for part in (1, 2):
            class_name = f"Day{day:02d}Part{part}"
            java_file = os.path.join(day_java_dir, f"{class_name}.java")

            create_file_if_missing(
                java_file,
                JAVA_TEMPLATE.format(
                    package=package,
                    class_name=class_name
                )
            )


def create_resources(year):
    year_resources_dir = os.path.join(
        RESOURCES_BASE_PATH, f"adventofcode{year}"
    )
    os.makedirs(year_resources_dir, exist_ok=True)

    for day in range(1, DAYS + 1):
        day_txt = os.path.join(
            year_resources_dir, f"day{day:02d}.txt"
        )
        create_file_if_missing(day_txt)


def main():
    mode, start_year, end_year = parse_args()

    for year in range(start_year, end_year + 1):
        if mode in ("code", "both"):
            create_code(year)

        if mode in ("resources", "both"):
            create_resources(year)

    print(f"Done: {mode} created for {start_year}–{end_year}")


if __name__ == "__main__":
    main()
