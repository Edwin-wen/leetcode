// ============================================================================
// 609. 在系统中查找重复文件 - 方法一：哈希表
//
// 【算法思路】
// 题目中每个目录字符串以空格分隔目录路径和若干「文件名(内容)」条目。利用哈希表以文件内容为键、完整文件路径列表为值进行聚合。
// 遍历结束后，哈希表中对应列表长度大于 1 的桶即表示内容完全相同的重复文件组。
//
// 【图示推演】
// paths = [「root/a 1.txt(abcd) 2.txt(efgh)」, 「root/c 3.txt(abcd)」]
//   解析并写入哈希表 d[content]:
//     「abcd」 -> [「root/a/1.txt」, 「root/c/3.txt」]  (长度 2 > 1)
//     「efgh」 -> [「root/a/2.txt」]                   (长度 1, 忽略)
//   输出: [[「root/a/1.txt」, 「root/c/3.txt」]]
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为 paths 中所有字符串的总字符长度。
// ============================================================================

func findDuplicate(paths []string) [][]string {
	d := map[string][]string{}
	for _, p := range paths {
		// 按空格拆分目录路径和文件名(内容)列表
		ps := strings.Split(p, " ")
		for i := 1; i < len(ps); i++ {
			j := strings.IndexByte(ps[i], '(')
			// 提取括号中的文件内容作为分组键
			content := ps[i][j+1 : len(ps[i])-1]
			name := ps[0] + "/" + ps[i][:j]
			// 拼接「目录/文件名」并追加到对应内容桶
			d[content] = append(d[content], name)
		}
	}
	ans := [][]string{}
	for _, e := range d {
		// 过滤出文件数量大于 1 的重复文件组
		if len(e) > 1 {
			ans = append(ans, e)
		}
	}
	return ans
}