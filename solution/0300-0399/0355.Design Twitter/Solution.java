// clang-format off
// ============================================================================
// 355. 设计推特 - 方法一：哈希表 + 优先队列（全局时间戳排序）
//
// 【题目描述】
// 设计一个简化版的推特(Twitter)，可以让用户实现发送推文，关注/取消关注其他用户，能够看见关注人（包括自己）的最近 10 条推文。
//
// 实现 Twitter 类：
//
// - Twitter() 初始化简易版推特对象
//
// - void postTweet(int userId, int tweetId) 根据给定的 tweetId 和 userId 创建一条新推文。每次调用此函数都会使用一个不同的 tweetId 。
//
// - List<Integer> getNewsFeed(int userId) 检索当前用户新闻推送中最近 10 条推文的 ID 。新闻推送中的每一项都必须是由用户关注的人或者是用户自己发布的推文。推文必须 按照时间顺序由最近到最远排序 。
//
// - void follow(int followerId, int followeeId) ID 为 followerId 的用户开始关注 ID 为 followeeId 的用户。
//
// - void unfollow(int followerId, int followeeId) ID 为 followerId 的用户不再关注 ID 为 followeeId 的用户。
//
// 示例：
//
// 输入
// ["Twitter", "postTweet", "getNewsFeed", "follow", "postTweet", "getNewsFeed", "unfollow", "getNewsFeed"]
// [[], [1, 5], [1], [1, 2], [2, 6], [1], [1, 2], [1]]
// 输出
// [null, null, [5], null, null, [6, 5], null, [5]]
//
// 解释
// Twitter twitter = new Twitter();
// twitter.postTweet(1, 5); // 用户 1 发送了一条新推文 (用户 id = 1, 推文 id = 5)
// twitter.getNewsFeed(1); // 用户 1 的获取推文应当返回一个列表，其中包含一个 id 为 5 的推文
// twitter.follow(1, 2); // 用户 1 关注了用户 2
// twitter.postTweet(2, 6); // 用户 2 发送了一个新推文 (推文 id = 6)
// twitter.getNewsFeed(1); // 用户 1 的获取推文应当返回一个列表，其中包含两个推文，id 分别为 -> [6, 5] 。推文 id 6 应当在推文 id 5 之前，因为它是在 5 之后发送的
// twitter.unfollow(1, 2); // 用户 1 取消关注了用户 2
// twitter.getNewsFeed(1); // 用户 1 获取推文应当返回一个列表，其中包含一个 id 为 5 的推文。因为用户 1 已经不再关注用户 2
//
// 提示：
//
// - 1 <= userId, followerId, followeeId <= 500
//
// - 0 <= tweetId <= 10^4
//
// - 所有推特的 ID 都互不相同
//
// - postTweet、getNewsFeed、follow 和 unfollow 方法最多调用 3 * 10^4 次
//
// - 用户不能关注自己
//
// 【算法思路】
// 为每个用户维护其按发送顺序追加的推文列表 userTweets 和关注集合 userFollowing，并用全局自增时间戳 time 记录每条推文的发布时间 tweets[tweetId]。
// 由于每位用户自身的推文列表天然按时间升序排列，检索 getNewsFeed(userId) 时只需收集自己及所有关注者各自最新的最多 10 条推文（更早的推文不可能进入前 10），再利用按时间戳降序的大根堆或 top-10 选择取出最近的 10 条推文即可。
// follow 与 unfollow 直接在关注集合上执行增删操作。
//
// 【图示推演】
//   postTweet(1, 5): time=1, userTweets[1]=[5], tweets[5]=1
//   follow(1, 2)   : userFollowing[1]={2}
//   postTweet(2, 6): time=2, userTweets[2]=[6], tweets[6]=2
//   getNewsFeed(1) : 候选用户 {1, 2} -> 收集各自最近推文 [5], [6]
//                    按时间降序取前 10 条 -> [6, 5]
//
// 【复杂度分析】
// 时间复杂度：postTweet / follow / unfollow 均为 O(1)；getNewsFeed 为 O(F * log(F))，其中 F 为该用户关注人数（每位用户至多取 10 条，Python 版使用 nlargest 为 O(F log 10) = O(F)）。
// 空间复杂度：O(U + T)，其中 U 为用户数，T 为总推文数。
// ============================================================================
// clang-format on

class Twitter {
    private Map<Integer, List<Integer>> userTweets;
    private Map<Integer, Set<Integer>> userFollowing;
    private Map<Integer, Integer> tweets;
    private int time;

    /** Initialize your data structure here. */
    public Twitter() {
        userTweets = new HashMap<>();
        userFollowing = new HashMap<>();
        tweets = new HashMap<>();
        time = 0;
    }

    /** Compose a new tweet. */
    public void postTweet(int userId, int tweetId) {
        // 将新推文追加到用户列表尾部，并分配递增全局时间戳
        userTweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(tweetId);
        tweets.put(tweetId, ++time);
    }

    /**
     * Retrieve the 10 most recent tweet ids in the user's news feed. Each item in the news feed
     * must be posted by users who the user followed or by the user herself. Tweets must be ordered
     * from most recent to least recent.
     */
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> following = userFollowing.getOrDefault(userId, new HashSet<>());
        Set<Integer> users = new HashSet<>(following);
        // 将用户自身纳入待检索推文源集合
        users.add(userId);
        // 构建按推文发布时间从新到旧排序的大根堆
        PriorityQueue<Integer> pq
            = new PriorityQueue<>(10, (a, b) -> (tweets.get(b) - tweets.get(a)));
        for (Integer u : users) {
            List<Integer> userTweet = userTweets.get(u);
            if (userTweet != null && !userTweet.isEmpty()) {
                // 每位用户至多仅需提取最新的 10 条推文加入候选堆
                for (int i = userTweet.size() - 1, k = 10; i >= 0 && k > 0; --i, --k) {
                    pq.offer(userTweet.get(i));
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        // 从堆顶依次取出最多 10 条最新推文
        while (!pq.isEmpty() && res.size() < 10) {
            res.add(pq.poll());
        }
        return res;
    }

    /** Follower follows a followee. If the operation is invalid, it should be a no-op. */
    public void follow(int followerId, int followeeId) {
        // 向关注者集合中添加被关注用户
        userFollowing.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    /** Follower unfollows a followee. If the operation is invalid, it should be a no-op. */
    public void unfollow(int followerId, int followeeId) {
        // 从关注者集合中移除被取消关注的用户
        userFollowing.computeIfAbsent(followerId, k -> new HashSet<>()).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */