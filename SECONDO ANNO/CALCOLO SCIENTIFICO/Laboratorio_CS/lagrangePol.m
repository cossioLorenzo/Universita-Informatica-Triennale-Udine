function [p] = lagrangePol(xx,yy,x_values)
m = length(x_values);
p = ones(1,m);
for j=1:m
    n = length(xx);
    l = ones(n,1);
    for i=1:n
        for k=1:n
            if(k~=i)
                l(i) = l(i) *((x_values(j) - xx(k))/(xx(i)-xx(k)));
            end
        end
        
    end
    p(j) = yy * l;
end
end