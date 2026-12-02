// ============================================================================
// 2182. 构造限制重复的字符串 - 方法一：贪心 + 双指针
// 【算法思路】
// 为使构造出的字符串字典序最大，应优先放置当前剩余的最大字母。先用长度为 26 的数组 cnt 统计每个小写字母的出现次数。
// 从大到小枚举字母 i（z 到 a），每次最多连续放置 min(cnt[i], repeatLimit) 个字母 i；若放置后 cnt[i] 仍大于 0，则用单调左移的指针 j 找到严格小于 i 且仍有剩余的最大字母，插入 1 个字母 j 作为分隔，随后继续放置字母 i，直到无法分隔或 cnt[i] 用完。
// 【图示推演】
// 以 s = 「cczazcc」, repeatLimit = 3 为例：
// 统计频次：cnt[a]=1, cnt[c]=4, cnt[z]=2
// i=z(25): 放置 min(2,3)=2 个 z -> ans=「zz」, cnt[z]=0
// i=c(2):  放置 min(4,3)=3 个 c -> ans=「zzccc」, cnt[c]=1 > 0
//          寻找 j<2 且 cnt[j]>0 -> j=a(0)，插入 1 个 a -> ans=「zzccca」, cnt[a]=0
//          继续放 c: 放置 min(1,3)=1 个 c -> ans=「zzcccac」, cnt[c]=0
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ|=26，指针 i、j 均单调左移。
// 空间复杂度：O(|Σ|)，仅需长度为 26 的计数数组（不计结果字符串空间）。
// ============================================================================

func repeatLimitedString(s string, repeatLimit int) string {
	// 统计 26 个小写字母的出现次数
	cnt := [26]int{}
	for _, c := range s {
		cnt[c-'a']++
	}
	var ans []byte
	// 从大到小枚举字母 i，j 维护严格小于 i 的最大可用字母
	for i, j := 25, 24; i >= 0; i-- {
		j = min(j, i-1)
		for {
			// 连续放置不超过 repeatLimit 个字母 i
			for k := min(cnt[i], repeatLimit); k > 0; k-- {
				ans = append(ans, byte(i+'a'))
				cnt[i]--
			}
			if cnt[i] == 0 {
				break
			}
			// 若字母 i 未用完，寻找次大可用字母 j 进行分隔
			for j >= 0 && cnt[j] == 0 {
				j--
			}
			if j < 0 {
				break
			}
			// 插入 1 个字母 j 以便下一轮继续放置字母 i
			ans = append(ans, byte(j+'a'))
			cnt[j]--
		}
	}
	return string(ans)
}