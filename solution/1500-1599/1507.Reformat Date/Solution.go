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

func reformatDate(date string) string {
	s := strings.Split(date, " ")
	// 去除日期末尾两位序数后缀并转为整数
	day, _ := strconv.Atoi(s[0][:len(s[0])-2])
	months := " JanFebMarAprMayJunJulAugSepOctNovDec"
	// 通过月份缩写位置整除 3 加 1 计算 1..12 月份
	month := strings.Index(months, s[1])/3 + 1
	year, _ := strconv.Atoi(s[2])
	return fmt.Sprintf("%d-%02d-%02d", year, month, day)
}