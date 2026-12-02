// ============================================================================
// 726. 原子的数量 - 方法一：逆序扫描 + 栈维护括号倍数
//
// 【算法思路】
// 由于下标系数总是写在原子或右括号右侧，采用从右向左逆序扫描可以直接在进入括号前获知外层倍数。
// 遇到数字时解析完整整数 freq；遇到右括号「)」时将当前 multiplier 压栈并乘以 max(freq, 1)，清零 freq。
// 遇到左括号「(」时弹栈恢复外层倍数；遇到小写或大写字母时拼出完整原子名，将 max(freq, 1) * multiplier 计入哈希表。
// 最后提取所有原子名按字典序排序，输出原子名及大于 1 的计数。
//
// 【图示推演】
// formula = 「Mg(OH)2」, 初始 multiplier = 1, freq = 0, stk = []
// i=6 「2」 -> freq = 2
// i=5 「)」 -> stk.push(1), multiplier = 1*2 = 2, freq = 0
// i=4 「H」 -> cnt[H] += 1*2 = 2;  i=3 「O」 -> cnt[O] += 1*2 = 2
// i=2 「(」 -> multiplier = stk.pop() = 1
// i=1..0 「Mg」 -> cnt[Mg] += 1*1 = 1 -> 排序输出 「H2MgO2」
//
// 【复杂度分析】
// 时间复杂度 O(n + k log k)，空间复杂度 O(n)，其中 n 为化学式长度，k 为不同原子种类数。
// ============================================================================

func countOfAtoms(formula string) string {
	cnt := map[string]int{}
	var stack []int
	multiplier, freq := 1, 0
	for i := len(formula) - 1; i >= 0; i-- {
		c := formula[i]
		if c >= 'a' && c <= 'z' {
			// 若当前为小写字母，继续向左找到对应的大写首字母以截取原子名
			end := i
			i--
			for i >= 0 && formula[i] >= 'a' && formula[i] <= 'z' {
				i--
			}
			// 将当前原子个数乘以外层嵌套倍数后累计到哈希表
			cnt[formula[i:end+1]] += max(freq, 1) * multiplier
			freq = 0
		} else if c >= 'A' && c <= 'Z' {
			cnt[formula[i:i+1]] += max(freq, 1) * multiplier
			freq = 0
		} else if c >= '0' && c <= '9' {
			freq = int(c - '0')
			p := 10
			// 从低位到高位逆序累加多位数下标 freq
			for i-1 >= 0 && formula[i-1] >= '0' && formula[i-1] <= '9' {
				i--
				freq += p * int(formula[i]-'0')
				p *= 10
			}
		} else if c == ')' {
			// 遇到右括号时压栈保存当前倍数，并将括号外系数乘入 multiplier
			stack = append(stack, multiplier)
			multiplier *= max(freq, 1)
			freq = 0
		} else {
			// 遇到左括号时弹栈还原外层倍数
			multiplier = stack[len(stack)-1]
			stack = stack[:len(stack)-1]
		}
	}
	keys := make([]string, 0, len(cnt))
	for k := range cnt {
		keys = append(keys, k)
	}
	sort.Strings(keys)
	ans := []byte{}
	for _, key := range keys {
		ans = append(ans, key...)
		if cnt[key] > 1 {
			ans = append(ans, strconv.Itoa(cnt[key])...)
		}
	}
	return string(ans)
}
