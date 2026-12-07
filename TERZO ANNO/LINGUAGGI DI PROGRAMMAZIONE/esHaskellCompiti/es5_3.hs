-- 3. Si scrivano le funzioni preorder e postorder che calcolano le liste degli elementi nelle
--    visite anticipata e posticipata:
--      (a) con ricorsione esplicita e concatMap;
--      (b) con treefold;
--
--      preorder t2 == [1,2,4,5,3,6,7]
--      postorder t2 == [4,5,2,3,7,6,1]
--
data Tree a = Node a [Tree a]
  deriving (Eq, Show)

t2 = Node 1 [Node 2 [Node 4 [], Node 5 []], Node 3 [], Node 6 [Node 7 []]]

treefold f (Node x ts) = f x (map (treefold f) ts)

preorder :: Tree a -> [a]
preorder (Node x ts) = x : concatMap preorder ts

postorder :: Tree a -> [a]
postorder (Node x ts) = concatMap postorder ts ++ [x]


preorder2 = treefold (\x yss -> x : concat yss)
postorder2 = treefold (\x yss -> concat yss ++ [x])

-- done
