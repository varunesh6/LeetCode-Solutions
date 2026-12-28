update Salary Set sex =
case 
when sex = 'f' then 'm'
when sex = 'm' then 'f'
else sex
end;