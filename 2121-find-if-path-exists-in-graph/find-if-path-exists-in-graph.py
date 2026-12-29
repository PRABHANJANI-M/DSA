class Solution(object):
    def validPath(self, n, edges, source, destination):
        if source == destination:
            return True
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        s = [False] * n
        s[source] = True
        q = [source]
        while q:
            x = q.pop()
            for y in g[x]:
                if not s[y]:
                    if y == destination:
                        return True
                    s[y] = True
                    q.append(y)
        return False
        """
        :type n: int
        :type edges: List[List[int]]
        :type source: int
        :type destination: int
        :rtype: bool
        """
        