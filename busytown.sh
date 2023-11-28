<<<<<<< HEAD   (7f79c3 Snap for 5754798 from f1827c37b50434598d91e7df414f985343e2e7)
=======
#!/bin/bash
set -e

SCRIPT_DIR="$(cd $(dirname $0) && pwd)"

"$SCRIPT_DIR"/gradlew -p "$SCRIPT_DIR" -I "$SCRIPT_DIR"/busytown.gradle --no-daemon :core:build :runners:android-gradle-plugin:build :runners:gradle-integration-tests:build zipMaven copyRepository
>>>>>>> BRANCH (77665b Remove -language-version flags from dokka am: 7b150bbe96)
