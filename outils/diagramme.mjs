// Dessine le schema relationnel a partir de information_schema.
// Usage : node diagramme.mjs colonnes.tsv cles.tsv sortie.svg
// (npm install @viz-js/viz)
import fs from 'node:fs';
import { createRequire } from 'node:module';
import { pathToFileURL } from 'node:url';
const { instance } = await import(pathToFileURL(createRequire(process.cwd() + '/').resolve('@viz-js/viz')).href);

const [, , fCols, fCles, sortie] = process.argv;
const lire = f => fs.readFileSync(f, 'utf8').trim().split(/\r?\n/).map(l => l.split('\t'));
const couleurs = ['#DDEBF7', '#FCE4D6', '#E2EFDA', '#FFF2CC', '#E4DFEC'];
const schemas = {};
for (const [s, t, c, type, cle] of lire(fCols)) ((schemas[s] ??= {})[t] ??= []).push({ c, type, cle });

let dot = 'digraph g { rankdir=LR; nodesep=0.3; ranksep=1.1; node [shape=plain fontname="Arial" fontsize=10]; edge [color="#555555" arrowhead=none arrowtail=crow dir=both];\n';
Object.entries(schemas).forEach(([s, tables], i) => {
  dot += `subgraph cluster_${s} { label=<<b>${s}</b>>; fontname="Arial"; fontsize=16; style=filled; color="${couleurs[i % 5]}";\n`;
  for (const [t, cols] of Object.entries(tables)) {
    const lignes = cols.map(({ c, type, cle }) =>
      `<tr><td align="left" port="${c}">${cle === 'PRI' ? `<b>${c}</b> (PK)` : c}</td><td align="left"><font color="#666666">${type}</font></td></tr>`).join('');
    dot += `"${s}.${t}" [label=<<table border="0" cellborder="1" cellspacing="0" cellpadding="3" bgcolor="white" color="#999999"><tr><td colspan="2" bgcolor="#34495E"><font color="white"><b>${t}</b></font></td></tr>${lignes}</table>>];\n`;
  }
  dot += '}\n';
});
for (const [s, t, c, rs, rt, rc] of lire(fCles)) dot += `"${s}.${t}":"${c}" -> "${rs}.${rt}":"${rc}";\n`;
fs.writeFileSync(sortie, (await instance()).renderString(dot + '}', { format: 'svg' }));
