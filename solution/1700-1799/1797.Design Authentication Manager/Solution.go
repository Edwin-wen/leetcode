// ============================================================================
// 1797. 设计一个验证系统 - 方法一：哈希表
//
// 【算法思路】
// 使用哈希表 d 记录每个验证码 tokenId 的过期时刻。
// generate 直接将 d[tokenId] 设为 currentTime + timeToLive；
// renew 仅当 tokenId 存在且其过期时刻严格大于 currentTime（过期优先于续期）时，才将其更新为 currentTime + timeToLive；
// countUnexpiredTokens 遍历哈希表所有值，统计过期时刻严格大于 currentTime 的条目数。
//
// 【图示推演】
// timeToLive = 5:
//   generate('aaa', 2) -> d['aaa'] = 7
//   countUnexpiredTokens(6) -> 7 > 6, 返回 1
//   renew('aaa', 8) -> 7 <= 8 已过期，忽略
//   countUnexpiredTokens(8) -> 无大于 8 的条目，返回 0
//
// 【复杂度分析】
// 时间复杂度：generate 和 renew 为 O(1)，countUnexpiredTokens 为 O(n)。
// 空间复杂度：O(n)，其中 n 为哈希表中存储的验证码总数。
// ============================================================================

type AuthenticationManager struct {
	t int
	d map[string]int
}

func Constructor(timeToLive int) AuthenticationManager {
	return AuthenticationManager{timeToLive, map[string]int{}}
}

func (this *AuthenticationManager) Generate(tokenId string, currentTime int) {
	// 写入验证码的过期时刻
	this.d[tokenId] = currentTime + this.t
}

func (this *AuthenticationManager) Renew(tokenId string, currentTime int) {
	// 不存在或已过期则直接忽略续期
	if v, ok := this.d[tokenId]; !ok || v <= currentTime {
		return
	}
	this.Generate(tokenId, currentTime)
}

func (this *AuthenticationManager) CountUnexpiredTokens(currentTime int) int {
	ans := 0
	for _, exp := range this.d {
		// 统计过期时刻严格大于当前时间的验证码数量
		if exp > currentTime {
			ans++
		}
	}
	return ans
}

/**
 * Your AuthenticationManager object will be instantiated and called as such:
 * obj := Constructor(timeToLive);
 * obj.Generate(tokenId,currentTime);
 * obj.Renew(tokenId,currentTime);
 * param_3 := obj.CountUnexpiredTokens(currentTime);
 */