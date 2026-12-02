// ============================================================================
// 1507. 转变日期格式 - 方法一：模拟
// 【算法思路】
// 输入日期严格遵循「Day Month Year」格式，按空格拆分为日、月、年三部分。
// 年份直接保留；月份通过英文缩写映射（或在拼接字符串中查找下标整除 3 加 1）转为两位数字；日期去掉末尾两位序数后缀（st/nd/rd/th）并补前导零，最后按 YYYY-MM-DD 拼接。
// 【图示推演】
// date = 「6th Jun 1933」
// 拆分 -> day=「6th」, month=「Jun」, year=「1933」
// 转换 -> day=「06」, month=「06」, year=「1933」
// 拼接 -> 「1933-06-06」
// 【复杂度分析】
// 时间复杂度：O(1)，空间复杂度：O(1)。
// ============================================================================

function reformatDate(date: string): string {
    const s = date.split(' ');
    const months = ' JanFebMarAprMayJunJulAugSepOctNovDec';
    // 去掉日期末尾两位后缀并解析为数字
    const day = parseInt(s[0].substring(0, s[0].length - 2));
    // 定位月份缩写在拼接串中的索引以换算月份序号
    const month = Math.floor(months.indexOf(s[1]) / 3) + 1;
    return `${s[2]}-${month.toString().padStart(2, '0')}-${day.toString().padStart(2, '0')}`;
}
