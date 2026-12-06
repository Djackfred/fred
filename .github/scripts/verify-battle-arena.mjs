import { readFileSync } from 'node:fs';
const path = 'battle-arena/index.html';
const html = readFileSync(path, 'utf8');
const checks = [
  ['HTML document', /<!doctype html>/i.test(html)],
  ['Three.js module', /three@0\.160\.0\/build\/three\.module\.js/.test(html)],
  ['Shared account gate', /mr-game-shared-auth/.test(html)],
  ['World collision system', /function moveWithCollision\(/.test(html)],
  ['Ground contact handling', /player\.mesh\.position\.y<-.35/.test(html)],
  ['Progressive movement boost', /player\.moveHold/.test(html)],
  ['Player input loop', /function update\(dt\)/.test(html)],
  ['Render loop', /function loop\(t\)/.test(html)],
  ['Game start control', /id="play"/.test(html)],
];
let failed = false;
for (const [label, ok] of checks) {
  console.log(`${ok ? 'PASS' : 'FAIL'}  ${label}`);
  if (!ok) failed = true;
}
if (failed) process.exit(1);
console.log('METARECALL CLOUD FACTORY: source checks passed.');
