// ============================================================================
// 1061. 按字典序排列最小的等效字符串 - 方法一：并查集（按最小字母合并）
//
// 【算法思路】
// 字符的等价关系具有自反性、对称性与传递性，恰好对应并查集维护的连通分量。
// 为 26 个小写字母建立父节点数组 p，合并一对等价字符的根节点 px 与 py 时，始终将字典序较大的根挂到较小的根下面，使每个等价类的代表元始终是该类中的最小字母。
// 处理完 s1 与 s2 后，将 baseStr 中的每个字符替换为 find(c) 对应的代表元字母即得字典序最小的等价串。
//
// 【图示推演】
// s1 = 「parker」, s2 = 「morris」, baseStr = 「parser」
// 合并等价对: (p,m)->m, (a,o)->a, (r,r)->r, (k,r)->k, (e,i)->e, (r,s)->k
// 等价类及最小代表元: {m,p}->m, {a,o}->a, {k,r,s}->k, {e,i}->e
// 逐位映射 「parser」: p->m, a->a, r->k, s->k, e->e, r->k -> 输出 「makkek」
//
// 【复杂度分析】
// 时间复杂度：O((n + m) * alpha(26))，其中 n = len(s1)，m = len(baseStr)；空间复杂度：O(26) = O(1)。
// ============================================================================

func smallestEquivalentString(s1 string, s2 string, baseStr string) string {
	p := make([]int, 26)
	for i := 0; i < 26; i++ {
		p[i] = i
	}

	var find func(int) int
	find = func(x int) int {
		// 路径压缩查找字符所属等价类的最小代表元
		if p[x] != x {
			p[x] = find(p[x])
		}
		return p[x]
	}

	for i := 0; i < len(s1); i++ {
		x := int(s1[i] - 'a')
		y := int(s2[i] - 'a')
		px := find(x)
		py := find(y)
		// 按节点编号大小合并，大序号根指向小序号根
		if px < py {
			p[py] = px
		} else {
			p[px] = py
		}
	}

	var s []byte
	for i := 0; i < len(baseStr); i++ {
		// 根据并查集映射还原字典序最小的结果字符串
		s = append(s, byte('a'+find(int(baseStr[i]-'a'))))
	}

	return string(s)
}
