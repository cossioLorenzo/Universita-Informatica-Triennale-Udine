-- 9. ⋆ Si scriva una funzione delete che rimuove un valore da un BST. Un nodo con due figli si
--    elimina sostituendone il valore con il minimo del sottoalbero destro, che viene a sua volta
--    rimosso.
--    toList (delete 5 t1) == [1,2,3,4,6,8]
--    delete 7 t1 == t1
--
-- toList presente nell'es 4.5
--
data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

delete :: Ord a => a -> BST a -> BST a
delete k Void = Void
delete k (Node n l r) 
    | k > n               = (Node n l (delete k r))
    | k < n               = (Node n (delete k l) r)
    | k == n && r == Void = l 
    | k == n && l == Void = r
    | otherwise           = (Node min l (delete min r))
  where 
    min = bstMin r
    bstMin (Node x Void _) = x 
    bstMin (Node _ l' _)   = bstMin l'
    --  bstMin in questo caso non terminerà mai con Void

-- done

     
