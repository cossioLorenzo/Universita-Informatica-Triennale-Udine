-- 4. Si scriva una funzione paths che calcola tutti i cammini dalla radice a una foglia, sia con
--    ricorsione esplicita e list comprehension sia con treefold.
--    paths t2 == [[1,2,4],[1,2,5],[1,3],[1,6,7]]

data Tree a = Node a [Tree a]
  deriving (Eq, Show)

t2 = Node 1 [Node 2 [Node 4 [], Node 5 []], Node 3 [], Node 6 [Node 7 []]]

treefold f (Node x ts) = f x (map (treefold f) ts)

paths :: Tree a -> [[a]]
paths (Node a []) = [[a]]
paths (Node a ts) = [a : p | t <- ts, p <- paths t]  

paths2 = treefold f
  where
    f x []  = [[x]]
    f x yss = [x : p | ys <- yss, p <- ys]

-- done
