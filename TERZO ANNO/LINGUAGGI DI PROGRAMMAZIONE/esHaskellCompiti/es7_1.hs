-- 1. Si definiscano il trie vuoto empty, la funzione singleton che costruisce il trie contenente
--    una sola stringa (sia per ricorsione sia con foldr) e il predicato member.
--    
--    singleton "ab" == Trie False [('a', Trie False [('b', Trie True [])])]
--    member "can" dict == True
--    member "ca" dict == False

data Trie = Trie Bool [(Char, Trie)]
  deriving (Eq, Show)

-- dict = fromList ["casa","cane","can","re","rete"]

empty = Trie False []

singleton :: String -> Trie
singleton []     = Trie True []
singleton (x:xs) = Trie False [(x, singleton xs)]

singleton2 xs = foldr (\x acc -> Trie False [(x,acc)]) (Trie True []) xs

member :: String -> Trie -> Bool
member [] (Trie b _) = b
member (_:_) (Trie _ []) = False
member (c:cs) (Trie b ((k, sub) : ts))
  | c == k    = member cs sub
  | otherwise = member (c:cs) (Trie b ts)

-- done
