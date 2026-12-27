/** Runs Gradle on any system: `node scripts/gradle.mjs <task>...` */

import { spawnSync } from 'node:child_process';
import { dirname, join } from 'node:path';
import { fileURLToPath } from 'node:url';

export const root = join(dirname(fileURLToPath(import.meta.url)), '..');

/** Runs a command line in the project folder and ends the script when it fails. */
export function run(command) {
  const { status } = spawnSync(command, { cwd: root, shell: true, stdio: 'inherit' });
  if (status !== 0) process.exit(status ?? 1);
}

export const gradle = (...tasks) => run(`${process.platform === 'win32' ? '.\\gradlew.bat' : './gradlew'} ${tasks.join(' ')} --console=plain --quiet`);

if (process.argv[1] === fileURLToPath(import.meta.url)) gradle(...process.argv.slice(2));
