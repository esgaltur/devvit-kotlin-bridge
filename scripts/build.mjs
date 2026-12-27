/** Builds what the npm package holds: `dist/` (TypeScript) and `maven/` (the Kotlin library as a Maven repository). */

import { rmSync } from 'node:fs';
import { join } from 'node:path';
import { gradle, root, run } from './gradle.mjs';

for (const folder of ['dist', 'maven']) rmSync(join(root, folder), { recursive: true, force: true });
run('npx tsc -p server');
run('npx tsc -p web');
gradle('publishAllPublicationsToNpmPackageRepository');
