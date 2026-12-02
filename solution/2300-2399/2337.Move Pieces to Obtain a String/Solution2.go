// ============================================================================
// 2337. 移动片段得到字符串 - 方法二：双指针（O(1) 空间优化）
// 【算法思路】
// 在方法一的基础上省去额外列表：使用双指针 i、j 分别在 start 和 target 上同步跳过 '_'。
// 若两指针同时到达末尾则返回 true；若仅一方到达末尾或 start[i] != target[j] 则返回 false。
// 否则校验移动方向合法性：'L' 必须满足 i >= j，'R' 必须满足 i <= j，通过后双指针同步后移。
// 【图示推演】
// 例1: start = 「_L__R__R_」, target = 「L______RR」
//      同步跳过 '_': (1,'L')与(0,'L')合法 -> (4,'R')与(7,'R')合法 -> (7,'R')与(8,'R')合法 => true
// 例2: start = 「R_L_」, target = 「__LR」 -> i=0('R'), j=2('L') 不匹配 => false
// 【复杂度分析】
// 时间复杂度：O(n)，双指针各自最多遍历字符串一次。
// 空间复杂度：O(1)，仅使用常数级指针变量。
// ============================================================================

func canChange(start string, target string) bool {
	n := len(start)
	i, j := 0, 0
	for {
		// 跳过 start 与 target 中的空位 '_'
		for i < n && start[i] == '_' {
			i++
		}
		for j < n && target[j] == '_' {
			j++
		}
		if i == n && j == n {
			return true
		}
		// 数量不等或对应字符不同直接返回 false
		if i == n || j == n || start[i] != target[j] {
			return false
		}
		// L 不能右移且 R 不能左移
		if start[i] == 'L' && i < j {
			return false
		}
		if start[i] == 'R' && i > j {
			return false
		}
		i, j = i+1, j+1
	}
}