// ============================================================================
// 1507. 转变日期格式 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 date ，它的格式为 Day Month Year ，其中：
//
// - Day 是集合 {"1st", "2nd", "3rd", "4th", ..., "30th", "31st"} 中的一个元素。
//
// - Month 是集合 {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"} 中的一个元素。
//
// - Year 的范围在 [1900, 2100] 之间。
//
// 请你将字符串转变为 YYYY-MM-DD 的格式，其中：
//
// - YYYY 表示 4 位的年份。
//
// - MM 表示 2 位的月份。
//
// - DD 表示 2 位的天数。
//
// 示例 1：
//
// 输入：date = "20th Oct 2052"
// 输出："2052-10-20"
//
// 示例 2：
//
// 输入：date = "6th Jun 1933"
// 输出："1933-06-06"
//
// 示例 3：
//
// 输入：date = "26th May 1960"
// 输出："1960-05-26"
//
// 提示：
//
// - 给定日期保证是合法的，所以不需要处理异常输入。
//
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
