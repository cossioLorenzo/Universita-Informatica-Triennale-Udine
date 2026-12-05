-- 3. Si scrivano il predicato bstElem, che determina se un valore è presente in un BST, e le
--    funzioni bstMin e bstMax, che ne calcolano (se esistono) il minimo e il massimo. Tutte
--    devono visitare un solo cammino dell’albero.
--    
--    bstElem 4 t1 == True
--    bstMax t1 == Just 8

data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

bstElem :: Ord a => a -> BST a -> Bool
bstElem _ Void = False
bstElem k (Node n l r) | k == n    = True
                       | k < n     = bstElem k l
                       | otherwise = bstElem k r

bstMax :: Ord a => BST a -> Maybe a
bstMax Void = Nothing
bstMax (Node n _ Void) = Just n
bstMax (Node _ _ r)    = bstMax r 

--duale
bstMin :: Ord a => BST a -> Maybe a
bstMin Void = Nothing
bstMin (Node n Void _) = Just n
bstMin (Node _ l _)    = bstMin l

-- done
