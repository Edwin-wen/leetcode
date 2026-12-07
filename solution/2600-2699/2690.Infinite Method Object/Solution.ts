// ============================================================================
// 2690. 无穷方法对象 - 方法一：Proxy 拦截属性访问
//
// 【算法思路】
// 无法预先在对象上定义无穷多个方法，因此使用 JavaScript 的 Proxy 包装一个空对象。
// 在 handler 中定义 get 捕获器拦截任意属性 prop 的读取操作，动态返回一个无参箭头函数，该函数调用时返回 prop.toString()。
//
// 【图示推演】
// 1. const obj = createInfiniteObject() -> 创建带 get 捕获器的 Proxy
// 2. 访问 obj['abc123'] -> 触发 get(_, 'abc123')，返回 () => 'abc123'
// 3. 执行 obj['abc123']() -> 调用返回的函数，输出 「abc123」
//
// 【复杂度分析】
// - 时间复杂度：O(1)，每次属性访问与函数调用均为常数时间。
// - 空间复杂度：O(1)，仅创建一个 Proxy 包装对象。
// ============================================================================

function createInfiniteObject(): Record<string, () => string> {
    // 使用 Proxy 代理空对象以拦截任意未知方法名的访问
    return new Proxy(
        {},
        {
            // get 捕获器动态返回一个返回属性名字符串的方法
            get: (_, prop) => () => prop.toString(),
        },
    );
}

/**
 * const obj = createInfiniteObject();
 * obj['abc123'](); // "abc123"
 */
