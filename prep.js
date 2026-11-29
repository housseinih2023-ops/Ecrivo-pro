const fs = require('fs'), p = require('path');
let manque = 0;
function cp(srcs, dst) {
  const f = srcs.find(x => fs.existsSync(p.join('node_modules', x)));
  if (!f) { manque++; console.log('ATTENTION : introuvable pour', dst); return; }
  fs.mkdirSync(p.dirname(dst), { recursive: true });
  fs.copyFileSync(p.join('node_modules', f), dst);
}
fs.mkdirSync('www/libs/tess/core', { recursive: true });
fs.mkdirSync('www/libs/tess/lang', { recursive: true });
fs.copyFileSync('index.html', 'www/index.html');
cp(['jszip/dist/jszip.min.js'], 'www/libs/jszip.min.js');
cp(['html2canvas/dist/html2canvas.min.js'], 'www/libs/html2canvas.min.js');
cp(['jspdf/dist/jspdf.umd.min.js'], 'www/libs/jspdf.umd.min.js');
cp(['mammoth/mammoth.browser.min.js'], 'www/libs/mammoth.browser.min.js');
cp(['pdfjs-dist/build/pdf.min.js'], 'www/libs/pdf.min.js');
cp(['pdfjs-dist/build/pdf.worker.min.js'], 'www/libs/pdf.worker.min.js');
cp(['qrcode-generator/qrcode.js', 'qrcode-generator/dist/qrcode.js'], 'www/libs/qrcode.js');
cp(['xlsx/dist/xlsx.full.min.js'], 'www/libs/xlsx.full.min.js');
cp(['tesseract.js/dist/tesseract.min.js'], 'www/libs/tess/tesseract.min.js');
cp(['tesseract.js/dist/worker.min.js'], 'www/libs/tess/worker.min.js');
const core = p.join('node_modules', 'tesseract.js-core');
if (fs.existsSync(core)) fs.readdirSync(core).filter(f => /\.(js|wasm)$/.test(f)).forEach(f => fs.copyFileSync(p.join(core, f), p.join('www/libs/tess/core', f)));
else { manque++; console.log('ATTENTION : tesseract.js-core introuvable'); }
['eng', 'fra'].forEach(l => cp(['4.0.0_best_int', '4.0.0', '4.0.0_fast'].map(v => '@tesseract.js-data/' + l + '/' + v + '/' + l + '.traineddata.gz'), 'www/libs/tess/lang/' + l + '.traineddata.gz'));
console.log('Page et outils copiés dans www' + (manque ? ' (' + manque + ' élément(s) manquant(s))' : ''));
