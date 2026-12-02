// ============================================================================
// 1410. HTML 实体解析器 - 方法二：正则替换
// 【算法思路】
// 将 6 种 HTML 字符实体存入映射表 d，并将所有键用 「|」 拼接为全局正则表达式。
// 调用一次全局正则替换 text.replace(pattern, match => d[match])，即可单遍扫描完成所有合法实体的替换，且不会对替换后的字符产生二次替换。
// 【图示推演】
// 正则 pattern = /&quot;|&apos;|&amp;|&gt;|&lt;|&frasl;/g
// 输入 「x &gt; y &amp;&amp; x &lt; y」
// 正则依次捕获 &gt; -> >，&amp; -> &，&amp; -> &，&lt; -> <
// 输出 「x > y && x < y」
// 【复杂度分析】
// 时间复杂度：O(n)，单遍正则扫描替换；空间复杂度：O(1)（不含返回值）。
// ============================================================================

function entityParser(text: string): string {
    const d: { [key: string]: string } = {
        '&quot;': '"',
        '&apos;': "'",
        '&amp;': '&',
        '&gt;': '>',
        '&lt;': '<',
        '&frasl;': '/',
    };

    // 将所有 HTML 实体键拼装为全局正则表达式
    const pattern = new RegExp(Object.keys(d).join('|'), 'g');
    // 单遍扫描将匹配到的实体替换为对应字符
    return text.replace(pattern, match => d[match]);
}
