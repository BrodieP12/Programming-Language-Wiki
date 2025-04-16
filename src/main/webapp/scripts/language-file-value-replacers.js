function modifySingleQuoted(str, newItems) {
    const items = [...str.matchAll(/'([^']+)'/g)].map(m => m[1]);
    items.push(...newItems);
    return items.map(item => `'${item}'`).join(', ');
}

function modifyDoubleQuoted(str, newItems) {
    const items = [...str.matchAll(/"([^"]+)"/g)].map(m => m[1]);
    items.push(...newItems);
    return items.map(item => `"${item}"`).join(', ');
}

function modifyIntoMethod(str, newItems) {
    const items = [...str.matchAll(/"([^"]+)"\.into\(\)/g)].map(m => m[1]);
    items.push(...newItems);
    return items.map(item => `"${item}".into()`).join(', ');
}

function modifyAssignments(str, newItems) {
    const lines = str.split('\n').filter(l => l.trim());
    let maxIndex = Math.max(...lines.map(l => +(l.match(/\[(\d+)\]/)[1])));
    const newLines = newItems.map((item, i) =>
        `  user.favorite_programming_languages[${maxIndex + i + 1}] := '${item}';`
    );
    return [...lines, ...newLines].join('\n');
}

function modifySemicolonSeparated(str, newItems) {
    const items = str.split(/;\s*/).map(s => s.replace(/"/g, ''));
    items.push(...newItems);
    return items.map(item => `"${item}"`).join('; ');
}

function modifySpaceSeparated(str, newItems) {
    const items = [...str.matchAll(/"([^"]+)"/g)].map(m => m[1]);
    items.push(...newItems);
    return items.map(item => `"${item}"`).join(' ');
}
function modifySpaceWithoutQuoteSeparated(str, newItems) {
    const items = [...str.matchAll(/"([^"]+)"/g)].map(m => m[1]);
    items.push(...newItems);
    return items.map(item => `${item}`).join(' ');
}

function modifySlashEnclosed(str, newItems) {
    const items = str.slice(1, -1).split(/,\s*/).map(s => s.replace(/"/g, ''));
    items.push(...newItems);
    return `/${items.map(item => `"${item}"`).join(', ')}/`;
}

function replaceTemplate(template, data = {}) {
    return template.replace(
        /:\{\{([^{}\[\]]+)\[([^\[\]]*)\]:\}\}/g,  // Adjusted regex
        (match, varName, defaultValue) => {
            //console.log(varName)
            varName = varName.trim();
            //console.log(defaultValue);
            defaultValue = defaultValue.trim();

            return (data[varName] !== undefined && data[varName] !== '')
                ? data[varName]
                : defaultValue;
        }
    );
}
