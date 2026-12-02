# ============================================================================
# 2003. 每棵子树内缺失的最小基因值 - 方法一：自底向上链式 DFS
# 【算法思路】
# 由于所有节点的基因值互不相同，只有包含基因值 1 的节点 idx 及其所有祖先（即 idx 到根 0 的路径）的子树答案大于 1，其余节点答案均为 1。
# 先将所有答案初始化为 1；若树中不含基因值 1 则直接返回。否则从 idx 沿父指针一路向上走到根 0。
# 每到达一个祖先节点，用 DFS 遍历其尚未访问过的子树分支并将基因值记入 has 数组（vis 保证每个节点至多访问一次），同时指针 i 从 2 开始单调递增寻找最小未出现的基因值。
# 【图示推演】
# 以 parents = [-1,0,0,2], nums = [1,2,3,4] 为例：
#   树结构：0(1) ─┬─ 1(2)
#                └─ 2(3) ── 3(4)
#   基因 1 在节点 idx=0，其余节点 1,2,3 答案保持 1
#   从 idx=0 做 DFS 标记基因 {1,2,3,4}，i 从 2 递增至 5 ==> ans = [5,1,1,1]
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点至多被 DFS 访问一次，缺失基因值指针 i 单调递增不超过 n + 1。
# 空间复杂度：O(n)。
# ============================================================================

class Solution:
    def smallestMissingValueSubtree(
        self, parents: list[int], nums: list[int]
    ) -> list[int]:
        def dfs(i: int):
            # 已访问子树直接跳过，保证线性时间复杂度
            if vis[i]:
                return
            vis[i] = True
            if nums[i] < len(has):
                # 标记当前子树中出现的有效基因值
                has[nums[i]] = True
            for j in g[i]:
                dfs(j)

        n = len(nums)
        ans = [1] * n
        g = [[] for _ in range(n)]
        idx = -1
        for i, p in enumerate(parents):
            if i:
                g[p].append(i)
            if nums[i] == 1:
                # 记录基因值为 1 的节点下标 idx
                idx = i
        if idx == -1:
            return ans
        vis = [False] * n
        has = [False] * (n + 2)
        i = 2
        # 沿父节点链向上扩展子树，单调递增 i 查找最小缺失基因值
        while idx != -1:
            dfs(idx)
            while has[i]:
                i += 1
            ans[idx] = i
            idx = parents[idx]
        return ans
