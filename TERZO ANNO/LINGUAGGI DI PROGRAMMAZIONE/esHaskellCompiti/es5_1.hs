-- 1. Si scriva una generalizzazione della funzione foldr delle liste per gli alberi generici, con il
--    seguente tipo:
--    treefold :: (a -> [b] -> b) -> Tree a -> b

data Tree a = Node a [Tree a]
  deriving (Eq, Show)

t2 = Node 1 [Node 2 [Node 4 [], Node 5 []], Node 3 [], Node 6 [Node 7 []]]

treefold :: (a -> [b] -> b) -> Tree a -> b 
treefold f (Node x ts) = f x (map (treefold f) ts)
-- gli argomenti di f sono il nodo corrente e la lista dei sottoalberi figli già calcolati in f
--
-- done
