// clang-format off
// ============================================================================
// 1500. 设计文件分享系统 - 方法一：有序集合/小根堆 + 哈希映射
// 【算法思路】
// 使用递增计数器 cur 发放新用户 ID，并用小根堆（或 TreeSet）reused 回收已离开用户的 ID，加入时优先复用最小空闲 ID。
// 使用映射 userChunks 记录每个在线用户拥有的文件块集合；request 时遍历在线用户收集拥有该块的 ID（升序），若非空则同时将该块加入请求用户的集合。
// 【图示推演】
// join([1,2]) -> 分配 ID=1; join([2,3]) -> 分配 ID=2
// request(1, 3) -> 拥有块 3 的用户为 [2], 用户 1 获得块 3
// leave(1) -> ID=1 放入 reused 回收池并删除用户 1
// join([]) -> 优先从 reused 复用最小 ID=1
// 【复杂度分析】
// 时间复杂度：join/leave 为 O(log U + c)，request 为 O(U log U)（TreeMap 为 O(U)）；空间复杂度：O(U * c)。
// ============================================================================
// clang-format on

class FileSharing {
    private int chunks;
    private int cur;
    private TreeSet<Integer> reused;
    private TreeMap<Integer, Set<Integer>> userChunks;

    public FileSharing(int m) {
        cur = 0;
        chunks = m;
        reused = new TreeSet<>();
        userChunks = new TreeMap<>();
    }

    public int join(List<Integer> ownedChunks) {
        int userID;
        if (reused.isEmpty()) {
            ++cur;
            userID = cur;
        } else {
            // 优先从 TreeSet 中取出最小可复用用户 ID
            userID = reused.pollFirst();
        }
        userChunks.put(userID, new HashSet<>(ownedChunks));
        return userID;
    }

    public void leave(int userID) {
        reused.add(userID);
        userChunks.remove(userID);
    }

    public List<Integer> request(int userID, int chunkID) {
        if (chunkID < 1 || chunkID > chunks) {
            return Collections.emptyList();
        }
        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Set<Integer>> entry : userChunks.entrySet()) {
            if (entry.getValue().contains(chunkID)) {
                // TreeMap 按 userID 升序遍历，直接得到有序结果列表
                res.add(entry.getKey());
            }
        }
        if (!res.isEmpty()) {
            // 若存在持有该块的用户，请求方同步获得该文件块
            userChunks.computeIfAbsent(userID, k -> new HashSet<>()).add(chunkID);
        }
        return res;
    }
}

/**
 * Your FileSharing object will be instantiated and called as such:
 * FileSharing obj = new FileSharing(m);
 * int param_1 = obj.join(ownedChunks);
 * obj.leave(userID);
 * List<Integer> param_3 = obj.request(userID,chunkID);
 */